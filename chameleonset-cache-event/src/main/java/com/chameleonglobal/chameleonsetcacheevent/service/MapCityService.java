package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.dto.*;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.*;
import com.chameleonglobal.chameleonsetcacheevent.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MapCityService {
    @Autowired
    private WebClient.Builder webClientBuilder;
    private final CityCitRepository cityCitRepository;
    private final SupplierCityMapSciRepository supplierCityMapSciRepository;
    private final SupplierCitySciRepository supplierCitySciRepository;
    private final CompanyComRepository companyComRepository;
    static final Logger logger = LoggerFactory.getLogger(MapCityService.class);
    private String chameleonGLobalURL;
    private final CompanyintegratorCinRepository companyintegratorCinRepository;
    private DefaultRecord.ConnectionParametersChameleonGlobal connectionParameters;
    private List<Destination> destinations = Collections.synchronizedList(new ArrayList<>());

    public MapCityService(CityCitRepository cityCitRepository, SupplierCityMapSciRepository supplierCityMapSciRepository, SupplierCitySciRepository supplierCitySciRepository, CompanyComRepository companyComRepository, CompanyintegratorCinRepository companyintegratorCin) {
        this.cityCitRepository = cityCitRepository;
        this.supplierCityMapSciRepository = supplierCityMapSciRepository;
        this.supplierCitySciRepository = supplierCitySciRepository;
        this.companyComRepository = companyComRepository;
        this.companyintegratorCinRepository = companyintegratorCin;
    }

    @Transactional
    public void makeCacheEvent(String companyId) {
        //We need to know all CompanyCom with Sequence = 0 and if they have an CompanyintegratorCin
        List<CompanyCom> companyComs = null;
        if (StringUtils.hasText(companyId)) {
            companyComs = new ArrayList<>();
            companyComs.add(companyComRepository.findByCompanyCom(UUID.fromString(companyId), (long) 0));
        } else {
            companyComs = companyComRepository.findAllMasterCompanyAndEnabled();
        }

        if (!CollectionUtils.isEmpty(companyComs)) {
            List<CityCit> cityCitList = cityCitRepository.findAll();

            try {
                companyComs.forEach(companyCom -> {
                    logger.info("Start cache process to {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName());

                    //We need to check if the company have any integrator
                    if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
                        companyCom.getCompanyintegratorCins()
                                .stream().filter(CompanyintegratorCin::getCinEnabled)
                                .forEach(companyintegratorCin -> {
                                    logger.info("Start cache process to {} - {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName()
                                            , companyintegratorCin.getCinSupplierhubid());

                                    if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                                        SearchDestinationRQ searchDestinationRQ = new SearchDestinationRQ();

                                        try {
                                            loadConnectionParameters(companyintegratorCin);
                                            Login login = new Login();
                                            login.setUser(connectionParameters.username());
                                            login.setPassword(connectionParameters.password());
                                            login.setCmsUser(true);
                                            login.setPasswordEncrypted(true);
                                            searchDestinationRQ.setEnable(false);
                                            searchDestinationRQ.setRecursiveProcess(false);
                                            searchDestinationRQ.setLogin(login);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }

                                        try {
                                            List<Thread> threads = new ArrayList<>();
                                            StringBuffer sb = new StringBuffer();

                                            for (int i = 8001; i < 8046; i += 46) {
                                                int start = i;
                                                int end = i + 46;

                                                Thread thread = threadBuild(cityCitList.subList(start, end),sb,companyintegratorCin.getId().toString());
                                                threads.add(thread);
                                                thread.start();
                                            }

                                            // Aguardar todas as threads terminarem
                                            for (Thread thread : threads) {
                                                try {
                                                    thread.join();
                                                } catch (InterruptedException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                            String filePathMap = "src/main/resources/cidadesMap.sql";
                                            buildSql(filePathMap,sb);

                                           // cityMap(destinations, companyintegratorCin);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }

                                    }
                                });
                    }

                    logger.info("Final cache process to {} - {}", companyCom.getId().getComId().toString(), companyCom.getComName());
                });


                logger.info("Completed city map process");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized List<Destination> callSoapService(SearchDestinationRQ request, String url, String isoCountry, StringBuffer sb,String companyIntegratorId, String cityId) {
        SoapEnvelope soapEnvelope = null;
        List<Destination> destinations = new ArrayList<>();
        try {
            WebClient webClient = soapWebClient(url);
            String soapRequest = String.format("""
                    <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                                         xmlns:web="http://webservice.chameleonws.com/">
                                           <soapenv:Header/>
                                           <soapenv:Body>
                                               <web:searchDestination>
                                                   <destinationRQ><Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/><IsRecursiveProcess>false</IsRecursiveProcess><Enable>false</Enable><Destination>%s</Destination></destinationRQ>
                                               </web:searchDestination>
                                           </soapenv:Body>
                                       </soapenv:Envelope>
                    """, request.getLogin().getUser(), request.getLogin().getPassword(), request.getDestination());


            soapEnvelope = webClient.post()
                    .uri("/CommonsProcess")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(soapRequest)
                    .retrieve()
                    .bodyToMono(String.class)
                    .map(this::convertXmlToSoapEnvelope).block();

            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody() != null && soapEnvelope.getBody().getSearchDestinationResponse() != null && soapEnvelope.getBody().getSearchDestinationResponse().getReturnValue() != null) {
                        if (soapEnvelope.getBody().getSearchDestinationResponse().getReturnValue().getDestinations() != null && soapEnvelope.getBody().getSearchDestinationResponse().getReturnValue().getDestinations().getDestinationList() != null && !soapEnvelope.getBody().getSearchDestinationResponse().getReturnValue().getDestinations().getDestinationList().isEmpty()) {
                            Destination destination = soapEnvelope.getBody().getSearchDestinationResponse().getReturnValue().getDestinations().getDestinationList().stream().filter(
                                    dest -> dest.getCityName().equalsIgnoreCase(request.getDestination()) && dest.getCountryCode().equalsIgnoreCase(isoCountry)).findFirst().orElse(null);
                            if (destination != null) {
                                destinations.add(destination);
                            }else {
                                sb.append("INSERT INTO suppliercitymap_scm (scm_company_integrator, scm_city, scm_suppliercity) " +
                                        "VALUES ('" + companyIntegratorId + "','" + escapeSql(cityId) + "', " + null + ");\n");
                            }
                        }
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return destinations;
    }

    private SoapEnvelope convertXmlToSoapEnvelope(String xmlResponse) {
        try {
            JAXBContext context = JAXBContext.newInstance(SoapEnvelope.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            return (SoapEnvelope) unmarshaller.unmarshal(new StringReader(xmlResponse));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deserializar a resposta SOAP: " + e.getMessage(), e);
        }
    }

    private WebClient soapWebClient(String url) {
        return WebClient.builder().baseUrl(url)
                .exchangeStrategies(ExchangeStrategies.builder()
                        .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024))
                        .build())
                .build();
    }

    private void loadConnectionParameters(CompanyintegratorCin companyintegratorCin) throws Exception {
        if (this.connectionParameters == null) {

            if (companyintegratorCin == null)
                throw new Exception("HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new Exception("HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream()
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new Exception("Params not informed to environment: ");

            CompanyintegratorparamCip cipENDPOINT = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS_CHAMELEONGLOBAL.URL.code))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipUSERNAME = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS_CHAMELEONGLOBAL.USERNAME.code))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cipPASSWORD = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals(Constants.CONNECTION_PARAMS_CHAMELEONGLOBAL.PASSWORD.code))
                    .findFirst().orElse(null);

            if (cipENDPOINT == null || cipUSERNAME == null || cipPASSWORD == null)
                throw new Exception("One or more connection parameters not informed");

            this.connectionParameters = new DefaultRecord.ConnectionParametersChameleonGlobal(
                    cipENDPOINT.getId().getCipValue(),
                    cipUSERNAME.getId().getCipValue(),
                    cipPASSWORD.getId().getCipValue()
            );
        }
    }

    public void cityMap(List<Destination> destinations, CompanyintegratorCin companyintegratorCin) {

        List<SupplierCitySci> supplierCity = this.supplierCitySciRepository.findAll();
        List<SupplierCityMapSci> supplierCityMap = this.supplierCityMapSciRepository.findAll();
        StringBuilder builderSci = new StringBuilder();
        StringBuilder builderMap = new StringBuilder();

        String filePath = "src/main/resources/cidadesSci6.sql";
        String filePathMap = "src/main/resources/cidadesMap.sql";

        try {
            destinations.forEach(destination -> {

                SupplierCitySci supplierCitySci = supplierCity.stream()
                        .filter(citySci -> citySci.getId().equals(companyintegratorCin.getId()) &&
                                citySci.getSupplierCity().equalsIgnoreCase(destination.getCityCode()))
                        .findFirst()
                        .orElse(null);

                if (supplierCitySci == null) {
                    SupplierCityMapSci supplierCityMapSci = supplierCityMap.stream()
                            .filter(suppliercountryMap -> suppliercountryMap.getId().equals(companyintegratorCin.getId()) &&
                                    suppliercountryMap.getSupplierCity().equalsIgnoreCase(destination.getCityCode()))
                            .findFirst()
                            .orElse(null);

                    if (supplierCityMapSci == null) {
                        CityCit cityCit = cityCitRepository.findByCityCit(destination.getCountryCode(), destination.getCityName());
                        if (cityCit != null) {
                            builderSci.append("INSERT INTO suppliercity_sci (sci_company_integrator, sci_city, sci_suppliercity) " +
                                    "VALUES ('" + companyintegratorCin.getId().toString() + "','" + cityCit.getId() + "', " + "'" + escapeSql(destination.getCityCode()) + "'" + ");\n");

                        }
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        buildSql(filePath, builderSci);
        buildSql(filePathMap, builderMap);
    }

    public void buildSql(String filepath, StringBuilder stringBuilder) {
        File file = new File(filepath);
        try (FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.write(stringBuilder.toString());
            System.out.println("Arquivo SQL gerado com sucesso em: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Erro ao gerar o arquivo SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void buildSql(String filepath, StringBuffer stringBuilder) {
        File file = new File(filepath);
        try (FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.write(stringBuilder.toString());
            System.out.println("Arquivo SQL gerado com sucesso em: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Erro ao gerar o arquivo SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String escapeSql(String input) {
        if (input == null) return "";
        return input.replace("'", "''").replace("\\", "\\\\");
    }

    private Thread threadBuild(List<CityCit> cityCitList, StringBuffer sb, String companyIntegratorId) {
        return new Thread(() -> {
            SearchDestinationRQ searchDestinationRQ2 = new SearchDestinationRQ();
            Login login = new Login();
            login.setUser(connectionParameters.username());
            login.setPassword(connectionParameters.password());
            login.setCmsUser(true);
            login.setPasswordEncrypted(true);
            searchDestinationRQ2.setEnable(false);
            searchDestinationRQ2.setRecursiveProcess(false);
            searchDestinationRQ2.setLogin(login);
            searchDestinationRQ2.setLogin(login);
            cityCitList.forEach(cityCit -> {
                searchDestinationRQ2.setDestination(cityCit.getCitNameEn());
                destinations.addAll(callSoapService(searchDestinationRQ2, connectionParameters.url(), cityCit.getCitCountry().getCtrIso2(),sb,companyIntegratorId,cityCit.getId().toString()));
            });
        });
    }
}

