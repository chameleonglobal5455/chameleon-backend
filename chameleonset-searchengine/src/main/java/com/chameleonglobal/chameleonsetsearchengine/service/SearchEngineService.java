package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.CancellationPolicyRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SearchAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.TransferAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.*;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyuserCouRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.EventEveRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.GlobalParametersGlpRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Objects;

@Slf4j
@Service
public class SearchEngineService {

    private CompanyCom companyCom;
    private CompanyuserCou companyuserCou;
    final CompanyComRepository companyComRepository;
    final EventEveRepository eventEveRepository;
    final CompanyuserCouRepository companyuserCouRepository;
    final DowntownAirService downtownAirService;
    final ChameleonDailyTourService chameleonDailyTourService;
    final ChameleonHotelService chameleonHotelService;
    final ChameleonTransferService chameleonTransferService;
    final GlobalParametersGlpRepository globalParametersGlpRepository;
    final SearchLatitudeLongitudeService searchLatitudeLongitudeService;


    @Autowired
    public SearchEngineService(CompanyComRepository companyComRepository, EventEveRepository eventEveRepository, CompanyuserCouRepository companyuserCouRepository, DowntownAirService downtownAirService, ChameleonDailyTourService chameleonDailyTourService, ChameleonHotelService chameleonHotelService, ChameleonTransferService chameleonTransferService, GlobalParametersGlpRepository globalParametersGlpRepository, SearchLatitudeLongitudeService searchLatitudeLongitudeService) {
        this.companyComRepository = companyComRepository;
        this.eventEveRepository = eventEveRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.downtownAirService = downtownAirService;
        this.chameleonDailyTourService = chameleonDailyTourService;
        this.chameleonHotelService = chameleonHotelService;
        this.chameleonTransferService = chameleonTransferService;
        this.globalParametersGlpRepository = globalParametersGlpRepository;
        this.searchLatitudeLongitudeService = searchLatitudeLongitudeService;
    }

    public DefaultRecord.FlightResponse searchAir(DefaultRecord.AirRequest airRequest) {
        log.info("Search Air Request : {}", airRequest);

        CompanyCom companyCom = companyComRepository.findByCompanyCom(airRequest.companyId(), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        final DefaultRecord.FlightResponse[] flightResponse = {null};
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            companyCom.getCompanyintegratorCins()
                    .stream().filter(CompanyintegratorCin::getCinEnabled)
                    .forEach(companyintegratorCin -> {
                        MainAirService mainAirService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.DOWNTOWNTRAVEL.code)) {
                            mainAirService = downtownAirService;
                        }

                        if (mainAirService != null) {
                            mainAirService.companyId = airRequest.companyId().toString();
                            flightResponse[0] = mainAirService.search(airRequest);
                        }
                    });
        }

        log.info("Search Air Response : {}", flightResponse.length);

        return flightResponse[0];
    }

    public DailyTourAvailAsyncWithPaginationResponse searchDailyTour(DefaultRecord.ProductRequest productRequest) {
        log.info("Search Daily Tour Request : {}", productRequest);

        CompanyCom companyCom = companyComRepository.findByCompanyCom(productRequest.companyId(), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        DailyTourAvailAsyncWithPaginationResponse dTourResponse = null;
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            dTourResponse = companyCom.getCompanyintegratorCins()
                    .stream()
                    .filter(CompanyintegratorCin::getCinEnabled)
                    .map(companyintegratorCin -> {
                        MainChameleonService mainChameleonService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                            mainChameleonService = chameleonDailyTourService;
                        }

                        if (mainChameleonService != null) {
                            try {
                                mainChameleonService.supplierHubId = companyintegratorCin.getCinSupplierhubid();
                                mainChameleonService.companyId = productRequest.companyId().toString();

                                return mainChameleonService.searchDailyTour(productRequest);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        return null;
                    })
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        return dTourResponse;
    }

    public DailyTourDetailsRS searchDailyTourDetail( @RequestBody DefaultRecord.DetailRequest detailRequest) {
        log.info("Search Daily Tour Request : {}", detailRequest);

        CompanyCom companyCom = companyComRepository.findByCompanyCom(detailRequest.companyId(), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        DailyTourDetailsRS dDetailResponse = null;
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            dDetailResponse = companyCom.getCompanyintegratorCins()
                    .stream()
                    .filter(CompanyintegratorCin::getCinEnabled)
                    .map(companyintegratorCin -> {
                        MainChameleonService mainChameleonService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                            mainChameleonService = chameleonDailyTourService;
                        }

                        if (mainChameleonService != null) {
                            try {
                                mainChameleonService.supplierHubId = companyintegratorCin.getCinSupplierhubid();
                                mainChameleonService.companyId = detailRequest.companyId().toString();

                                return mainChameleonService.searchDailyTourDetail(detailRequest);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        return null;
                    })
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        return dDetailResponse;
    }

    public SearchAvailRS searchHotel(DefaultRecord.ProductRequest productRequest) {
        log.info("Search Hotel Request : {}", productRequest);
        CompanyCom companyCom = companyComRepository.findByCompanyCom(productRequest.companyId(), (long) 0);
        EventEve eventEve = eventEveRepository.findEventEveById(productRequest.eventId());
        if (companyCom == null && eventEve == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        GlobalparametersGlp radius = globalParametersGlpRepository.findById("RADIUS").orElse(null);

        SearchAvailRS searchAvailRS = null;
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            searchAvailRS = companyCom.getCompanyintegratorCins()
                    .stream()
                    .filter(CompanyintegratorCin::getCinEnabled)
                    .map(companyintegratorCin -> {
                        MainChameleonService mainChameleonService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                            mainChameleonService = chameleonHotelService;
                        }

                        if (mainChameleonService != null) {
                            try {
                                mainChameleonService.supplierHubId = companyintegratorCin.getCinSupplierhubid();
                                mainChameleonService.companyId = productRequest.companyId().toString();
                                if (productRequest.userId() != null)
                                    mainChameleonService.userId = productRequest.userId().toString();

                                return mainChameleonService.searchHotel(productRequest, eventEve, radius);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        return null;
                    })
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        return searchAvailRS;
    }

    public TransferAvailRS searchTransfer(DefaultRecord.TransferRequest transferRequest) {
        log.info("Search Transfer Request : {}", transferRequest);

        CompanyCom companyCom = companyComRepository.findByCompanyCom(transferRequest.companyId(), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        TransferAvailRS transferAvailRS = null;
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            transferAvailRS = companyCom.getCompanyintegratorCins()
                    .stream()
                    .filter(CompanyintegratorCin::getCinEnabled)
                    .map(companyintegratorCin -> {
                        MainChameleonService mainChameleonService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                            mainChameleonService = chameleonTransferService;
                        }

                        if (mainChameleonService != null) {
                            try {
                                mainChameleonService.supplierHubId = companyintegratorCin.getCinSupplierhubid();
                                mainChameleonService.companyId = transferRequest.companyId().toString();

                                return mainChameleonService.searchTransfer(transferRequest);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        return null;
                    })
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        return transferAvailRS;
    }

    public DefaultRecord.TimeApiResponse searchLatitudeLongitudeService(String latitude, String longitude) {
        return searchLatitudeLongitudeService.searchLocation(latitude, longitude);
    }

    public DefaultRecord.TimeZone searchLatitudeLongitudeServiceIPGeoLocation(String latitude, String longitude) {
        return searchLatitudeLongitudeService.searchLocationIPGeoLocation(latitude, longitude);
    }

    public DefaultRecord.DistanceIATA searchIATADistance(String iataFrom, String iataTo) {
        return searchLatitudeLongitudeService.searchLocationIATA(iataFrom, iataTo);
    }

    public CancellationPolicyRS searchHotelCancellationPolicy(DefaultRecord.HotelDetailRequest hotelDetailRequest) {
        log.info("Search Hotel Cancellation Policy Request : {}", hotelDetailRequest);

        CompanyCom companyCom = companyComRepository.findByCompanyCom(hotelDetailRequest.companyId(), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        CancellationPolicyRS cancellationPolicyRS = null;
        if (!CollectionUtils.isEmpty(companyCom.getCompanyintegratorCins())) {
            cancellationPolicyRS = companyCom.getCompanyintegratorCins()
                    .stream()
                    .filter(CompanyintegratorCin::getCinEnabled)
                    .map(companyintegratorCin -> {
                        MainChameleonService mainChameleonService = null;
                        if (companyintegratorCin.getCinSupplierhubid().equals(Constants.INTEGRATOR.CHAMELEONGLOBAL.code)) {
                            mainChameleonService = chameleonHotelService;
                        }

                        if (mainChameleonService != null) {
                            try {
                                mainChameleonService.supplierHubId = companyintegratorCin.getCinSupplierhubid();
                                mainChameleonService.companyId = hotelDetailRequest.companyId().toString();

                                return mainChameleonService.searchHotelCancellationPolicy(hotelDetailRequest);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        return null;
                    })
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        return cancellationPolicyRS;
    }
}
