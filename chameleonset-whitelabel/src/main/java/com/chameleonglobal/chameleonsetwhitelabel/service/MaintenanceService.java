package com.chameleonglobal.chameleonsetwhitelabel.service;

import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.Constants;
import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetwhitelabel.domain.model.*;
import com.chameleonglobal.chameleonsetwhitelabel.exception.ChameleonException;
import com.chameleonglobal.chameleonsetwhitelabel.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetwhitelabel.repository.WlparamsWlpRepository;
import com.chameleonglobal.chameleonsetwhitelabel.repository.WlparamssearchboxbgWsbRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class MaintenanceService {
    private static final String REDIS_KEY_PREFIX = "wl-config:";

    private final WlparamssearchboxbgWsbRepository wlparamssearchboxbgWsbRepository;
    private final LibraryCommons libraryCommons;
    private final CompanyComRepository companyComRepository;
    private final RestTemplate restTemplate;
    private final RedisTemplate<String, String> redisTemplate;
    private final WhiteLabelService whiteLabelService;
    private final WlparamsWlpRepository wlparamsWlpRepository;

    public MaintenanceService(WlparamssearchboxbgWsbRepository wlparamssearchboxbgWsbRepository, LibraryCommons libraryCommons, CompanyComRepository companyComRepository, RestTemplate restTemplate, RedisTemplate<String, String> redisTemplate, WhiteLabelService whiteLabelService, WlparamsWlpRepository wlparamsWlpRepository) {
        this.wlparamssearchboxbgWsbRepository = wlparamssearchboxbgWsbRepository;
        this.libraryCommons = libraryCommons;
        this.companyComRepository = companyComRepository;
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
        this.whiteLabelService = whiteLabelService;
        this.wlparamsWlpRepository = wlparamsWlpRepository;
    }

    public List<DefaultRecord.Slider> backgroundSlider(UUID companyId, int sequence) {
        List<WlparamssearchboxbgWsb> wlparamssearchboxbgWsbs = wlparamssearchboxbgWsbRepository.findAllSlider(companyId, sequence);

        return wlparamssearchboxbgWsbs.stream().map(this::convertToSlider).toList();
    }

    private DefaultRecord.Slider convertToSlider(WlparamssearchboxbgWsb wlparamssearchboxbgWsb) {
        return new DefaultRecord.Slider(
                wlparamssearchboxbgWsb.getId().getWsbSequence(),
                wlparamssearchboxbgWsb.getWsbOrder(),
                wlparamssearchboxbgWsb.getWsbEnabled(),
                Arrays.stream(Constants.MEDIA_TYPE.values())
                        .filter(e -> e.label.equals(wlparamssearchboxbgWsb.getWsbMediatype()))
                        .findFirst().orElse(Constants.MEDIA_TYPE.IMAGE),
                wlparamssearchboxbgWsb.getWsbMediapath()
        );
    }

    public List<DefaultRecord.Slider> updateBackgroundSlider(UUID companyId, int sequence, List<DefaultRecord.Slider> sliders) {
        //Based on the list of sliders we will update all information
        sliders.forEach(slider -> {
            wlparamssearchboxbgWsbRepository.saveAndFlush(convertToWlparamssearchboxbgWsb(companyId, sequence, slider.sequence(), slider));
        });

        removeAllRedisCache(companyId);

        //Return the list updated
        return backgroundSlider(companyId, sequence);
    }

    private WlparamssearchboxbgWsb convertToWlparamssearchboxbgWsb(UUID companyId, int sequence, int sliderSequence, DefaultRecord.Slider slider) {
        return new WlparamssearchboxbgWsb(
                new WlparamssearchboxbgWsbId(
                        companyId,
                        sequence,
                        sliderSequence
                ),
                new CompanyCom(
                        new CompanyComId(
                                companyId,
                                sequence
                        )
                ),
                slider.order(),
                slider.enabled(),
                slider.mediaType().label,
                slider.mediaPath()
        );
    }

    public void deleteBackgroundSlider(UUID companyId, int sequence, int sequenceSlider) throws Exception {
        WlparamssearchboxbgWsb wlparamssearchboxbgWsb = wlparamssearchboxbgWsbRepository.findAllSliderItem(companyId, sequence, sequenceSlider);
        if (wlparamssearchboxbgWsb == null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Slider not found!");

        //Remove file to AWS
        if (StringUtils.hasText(wlparamssearchboxbgWsb.getWsbMediapath()) && !wlparamssearchboxbgWsb.getWsbMediapath().equals("null"))
            libraryCommons.deleteFileToS3Bucket(wlparamssearchboxbgWsb.getWsbMediapath());

        wlparamssearchboxbgWsbRepository.delete(wlparamssearchboxbgWsb);

        removeAllRedisCache(companyId);
    }

    public DefaultRecord.Slider registerSlider(UUID companyId, int sequence, DefaultRecord.Slider slider) {
        BigInteger nextSequence = wlparamssearchboxbgWsbRepository.getNextSequence(companyId, sequence);
        nextSequence = nextSequence.add(BigInteger.ONE);

        WlparamssearchboxbgWsb wlparamssearchboxbgWsb = wlparamssearchboxbgWsbRepository.saveAndFlush(
                convertToWlparamssearchboxbgWsb(companyId, sequence, nextSequence.intValue(), slider)
        );

        removeAllRedisCache(companyId);

        return convertToSlider(wlparamssearchboxbgWsb);
    }

    public DefaultRecord.Slider registerBackgroundSliderAttach(UUID companyId, int sequence, int sequenceSlider, MultipartFile fileToUpload) {
        WlparamssearchboxbgWsb wlparamssearchboxbgWsb = wlparamssearchboxbgWsbRepository.findAllSliderItem(companyId, sequence, sequenceSlider);
        if (wlparamssearchboxbgWsb == null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Slider not found!");

        //Save the object inside the S2 - AWS first after that save the information
        String pathToUpload = "background-slider/attach/" + sequenceSlider + "/";

        String fileCompletePath = libraryCommons.uploadFileToS3Bucket(pathToUpload, fileToUpload);

        wlparamssearchboxbgWsb.setWsbMediapath(fileCompletePath);

        wlparamssearchboxbgWsb = wlparamssearchboxbgWsbRepository.saveAndFlush(wlparamssearchboxbgWsb);

        removeAllRedisCache(companyId);

        return convertToSlider(wlparamssearchboxbgWsb);
    }

    public void removeAllRedisCache(UUID companyId) {
        CompanyCom companyCom = companyComRepository.findByHash(companyId);
        if (companyCom == null)
            throw new ChameleonException(HttpStatusCode.valueOf(409), "Company not found!");

        Arrays.stream(Constants.LANGUAGES_CODE.values()).forEach(language -> {
            redisTemplate.delete(REDIS_KEY_PREFIX + language.label + ":" + companyId);
            redisTemplate.delete(REDIS_KEY_PREFIX + language.label + ":" + companyCom.getComDomainname());
        });
    }

    public DefaultRecord.Company updateWLParam(UUID companyId, int sequence, DefaultRecord.UpdateParamWL updateParamWL) throws Exception {
        if ((companyId == null))
            throw new ChameleonException(HttpStatusCode.valueOf(404), "Company or Sequence not found!");

        if (updateParamWL == null)
            throw new ChameleonException(HttpStatusCode.valueOf(404), "UpdateParamWL not found!");

        if (!StringUtils.hasText(updateParamWL.key()) || !StringUtils.hasText(updateParamWL.topic()) || !StringUtils.hasText(updateParamWL.code()) || !StringUtils.hasText(updateParamWL.value()))
            throw new ChameleonException(HttpStatusCode.valueOf(404), "UpdateParamWL not valid!");

        WlparamsWlp wlparamsWlp = wlparamsWlpRepository.findByKey(
                companyId, sequence, updateParamWL.key(), updateParamWL.topic(), updateParamWL.code()
        );

        if (wlparamsWlp == null)
            throw new ChameleonException(HttpStatusCode.valueOf(404), "WlparamsWlp not found!");

        CompanyCom companyCom = companyComRepository.findByHash(companyId);

        wlparamsWlpRepository.updateWlparamsWlp(wlparamsWlp.getId().getWlpCompany(), wlparamsWlp.getId().getWlpCompanySequence(),
                wlparamsWlp.getId().getWlpKey(), wlparamsWlp.getId().getWlpTopic(), wlparamsWlp.getId().getWlpCode(), updateParamWL.value());

        //Delete to search again and put on REDIS
        removeAllRedisCache(companyId);

        return whiteLabelService.wlInfo(companyId.toString(), companyCom.getComDomainname(), Constants.LANGUAGES_CODE.EN);
    }

    public String reloadWLInfo(UUID companyId) throws Exception {
        removeAllRedisCache(companyId);

        CompanyCom companyCom = companyComRepository.findByHash(companyId);

        whiteLabelService.wlInfo(companyId.toString(), companyCom.getComDomainname(), Constants.LANGUAGES_CODE.EN);

        return "Reload completed";
    }
}
