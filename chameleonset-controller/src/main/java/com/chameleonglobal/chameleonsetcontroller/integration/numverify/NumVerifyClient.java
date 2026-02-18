package com.chameleonglobal.chameleonsetcontroller.integration.numverify;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyintegratorCin;
import com.chameleonglobal.chameleonsetcontroller.domain.model.CompanyintegratorparamCip;
import com.chameleonglobal.chameleonsetcontroller.exception.ChameleonException;
import com.chameleonglobal.chameleonsetcontroller.integration.numverify.pojo.NumVerifyResponse;
import com.chameleonglobal.chameleonsetcontroller.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetcontroller.service.MainCacheIntegrator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class NumVerifyClient extends MainCacheIntegrator {
    private String accessKey;

    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    private final CompanyintegratorCinRepository companyintegratorCinRepository;

    public NumVerifyClient(CompanyintegratorCinRepository companyintegratorCinRepository) {
        super(companyintegratorCinRepository);

        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.supplierHubId = Constants.SUPPLIER_HUB_ID.NUMVERIFY.code;
    }

    @Override
    public void loadConnectionParameters() {
        if (!StringUtils.hasText(accessKey)) {
            CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findByComId(
                    UUID.fromString(this.companyId), this.supplierHubId);

            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream().filter(companyintegratorparamCip -> {
                        return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                    })
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Params not informed to environment: " + this.ENVIRONMENT);

            CompanyintegratorparamCip cipACCESS_KEY = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("ACCESS_KEY"))
                    .findFirst().orElse(null);

            if (cipACCESS_KEY == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "One or more connection parameters not informed");

            this.accessKey = cipACCESS_KEY.getId().getCipValue();
        }
    }

    private HttpHeaders buildHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept-Encoding", "gzip, deflate, br");
        return headers;
    }

    public NumVerifyResponse numVerifyResponse(String companyId, String phoneNumber) throws Exception {
        this.companyId = companyId;

        loadCompanyIntegrator();

        loadConnectionParameters();

        return new RestTemplate().exchange(
                "http://apilayer.net/api/validate?access_key=" + this.accessKey + "&number=" + phoneNumber + "&country_code=" + "&format=1",
                HttpMethod.GET,
                new HttpEntity<>(null, buildHeader()),
                NumVerifyResponse.class).getBody();
    }


}
