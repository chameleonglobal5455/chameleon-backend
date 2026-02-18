package com.chameleonglobal.chameleonsetwhitelabel.service;

import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.Constants;
import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetwhitelabel.domain.model.*;
import com.chameleonglobal.chameleonsetwhitelabel.repository.BookingreviewBkrRepository;
import com.chameleonglobal.chameleonsetwhitelabel.repository.CompanyComRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@Service
public class WhiteLabelService {
    private static final String REDIS_KEY_PREFIX = "wl-config:";
    final RedisTemplate<String, String> redisTemplate;
    final ObjectMapper objectMapper;
    final CompanyComRepository companyComRepository;
    final BookingreviewBkrRepository bookingreviewBkrRepository;

    public WhiteLabelService(RedisTemplate<String, String> redisTemplate, ObjectMapper objectMapper, CompanyComRepository companyComRepository, BookingreviewBkrRepository bookingreviewBkrRepository) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
        this.companyComRepository = companyComRepository;
        this.bookingreviewBkrRepository = bookingreviewBkrRepository;
    }

    public DefaultRecord.Company wlInfo(String hash, String domain, Constants.LANGUAGES_CODE language) throws Exception {
        if ((!StringUtils.hasText(hash)) && (!StringUtils.hasText(domain)))
            throw new Exception("Hash and Domain didn't informed");

        log.info("Search wl-info hash: {} - domain: {} - lang: {}", hash, domain, language);

        CompanyCom companyCom = null;
        if (StringUtils.hasText(hash)) {
            String companyStr = redisTemplate.opsForValue().get(REDIS_KEY_PREFIX + language.label + ":" + hash);
            if (StringUtils.hasText(companyStr))
                return objectMapper.readValue(companyStr, DefaultRecord.Company.class);

            companyCom = companyComRepository.findByHash(UUID.fromString(hash));
        }

        if (StringUtils.hasText(domain)) {
            String companyStr = redisTemplate.opsForValue().get(REDIS_KEY_PREFIX + language.label + ":" + domain);
            if (StringUtils.hasText(companyStr))
                return objectMapper.readValue(companyStr, DefaultRecord.Company.class);

            companyCom = companyComRepository.findByDomainName(domain);
        }

        if (companyCom == null)
            throw new Exception("Company not found");

        //SearchBox
        DefaultRecord.SearchBox searchBox = null;
        DefaultRecord.Theme theme = null;
        DefaultRecord.Links links = null;
        List<DefaultRecord.FqaItem> faqs = null;

        if (!CollectionUtils.isEmpty(companyCom.getWlparamsWlps())) {
            Set<WlparamsWlp> wlparamsWlpSearchBox = findWslParamType(companyCom.getWlparamsWlps(), Constants.WLPARAMS.SEARCHBOX);
            Set<WlparamsWlp> wlparamsWlpTheme = findWslParamType(companyCom.getWlparamsWlps(), Constants.WLPARAMS.THEME);
            Set<WlparamsWlp> wlparamsWlpFaqs = findWslParamType(companyCom.getWlparamsWlps(), Constants.WLPARAMS.FAQS);
            Set<WlparamsWlp> wlparamsWlpLinks = findWslParamType(companyCom.getWlparamsWlps(), Constants.WLPARAMS.LINKS);

            if (!CollectionUtils.isEmpty(wlparamsWlpSearchBox)) {
                WlparamsWlp wlpValueSearchBoxCT = findSearchwlparamsWlp(wlparamsWlpSearchBox, "color-text");
                WlparamsWlp wlpValueSearchBoxText = findSearchwlparamsWlp(wlparamsWlpSearchBox, "text");

                List<DefaultRecord.Slider> sliders = null;
                if (!CollectionUtils.isEmpty(companyCom.getWlparamssearchboxbgWsbs())) {
                    sliders = new ArrayList<>();
                    sliders.addAll(companyCom.getWlparamssearchboxbgWsbs().stream().map(this::convertToSlider).toList());
                }

                searchBox = new DefaultRecord.SearchBox(
                        wlpValueSearchBoxCT != null ? wlpValueSearchBoxCT.getId().getWlpValue() : null,
                        wlpValueSearchBoxText != null ? wlpValueSearchBoxText.getId().getWlpValue() : null,
                        sliders
                );
            }

            if (!CollectionUtils.isEmpty(wlparamsWlpTheme)) {
                WlparamsWlp wlpValueThemePR = findSearchwlparamsWlp(wlparamsWlpTheme, "primary");
                WlparamsWlp wlpValueThemeS = findSearchwlparamsWlp(wlparamsWlpTheme, "secondary");

                theme = new DefaultRecord.Theme(
                        buildThemeColor(wlpValueThemePR, wlpValueThemeS)
                );
            }

            if (!CollectionUtils.isEmpty(wlparamsWlpFaqs)) {
                faqs = wlparamsWlpFaqs.stream()
                        .map(wlparamsWlp -> new DefaultRecord.FqaItem(
                                wlparamsWlp.getId().getWlpCode(),
                                wlparamsWlp.getId().getWlpValue()))
                        .toList();
            }

            if (!CollectionUtils.isEmpty(wlparamsWlpLinks)) {
                List<DefaultRecord.TypeAndText> socialMedias = wlparamsWlpLinks.stream().
                        filter(wlparamsWlp -> wlparamsWlp.getId().getWlpTopic().equals("social_media"))
                        .map(wlparamsWlp -> new DefaultRecord.TypeAndText(
                                wlparamsWlp.getId().getWlpCode(),
                                wlparamsWlp.getId().getWlpValue()))
                        .toList();

                List<DefaultRecord.TypeAndText> helpFulList = wlparamsWlpLinks.stream().
                        filter(wlparamsWlp -> wlparamsWlp.getId().getWlpTopic().equals("helpful"))
                        .map(wlparamsWlp -> new DefaultRecord.TypeAndText(
                                wlparamsWlp.getId().getWlpCode(),
                                wlparamsWlp.getId().getWlpValue()))
                        .toList();
                links = new DefaultRecord.Links(socialMedias, helpFulList);
            }

        }

        List<BookingreviewBkr> bookingreviewBkrs = this.bookingreviewBkrRepository.findAllBookingreviewBkrHomologged();
        List<DefaultRecord.Review> reviews = null;
        if (!CollectionUtils.isEmpty(bookingreviewBkrs))
            reviews = new ArrayList<>(bookingreviewBkrs.stream().map(this::converToReview).toList());

        DefaultRecord.Company company = new DefaultRecord.Company(
                companyCom.getId().getComId().toString(),
                companyCom.getComName(),
                buildContactInfo(companyCom, language),
                buildOtherContactsInfo(companyCom.getCompanyotherCots(), language),
                searchBox,
                buildLogo(companyCom),
                theme,
                faqs,
                links,
                reviews
        );

        if (StringUtils.hasText(hash))
            redisTemplate.opsForValue().set(REDIS_KEY_PREFIX + language.label + ":" + hash, objectMapper.writeValueAsString(company), 7, TimeUnit.DAYS);

        if (StringUtils.hasText(domain))
            redisTemplate.opsForValue().set(REDIS_KEY_PREFIX + language.label + ":" + domain, objectMapper.writeValueAsString(company), 7, TimeUnit.DAYS);

        return company;
    }

    private DefaultRecord.Review converToReview(BookingreviewBkr bookingreviewBkr) {
        return new DefaultRecord.Review(
                bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getCompanyCom().getComName(),
                bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getCouFirstname() + " " + bookingreviewBkr.getBkrBookingid().getCompanyuserCou().getCouLastname(),
                bookingreviewBkr.getBkrStar(),
                bookingreviewBkr.getBkrReview(),
                bookingreviewBkr.getBkrDate()
        );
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

    private DefaultRecord.ThemeColor buildThemeColor(WlparamsWlp wlpValueThemePR, WlparamsWlp wlpValueThemeS) {
        return new DefaultRecord.ThemeColor(wlpValueThemePR.getId().getWlpValue() != null ? wlpValueThemePR.getId().getWlpValue() : null,
                wlpValueThemeS.getId().getWlpValue() != null ? wlpValueThemeS.getId().getWlpValue() : null);
    }

    private List<DefaultRecord.Contact> buildOtherContactsInfo(Set<CompanyotherCot> companyotherCots, Constants.LANGUAGES_CODE language) {
        if (companyotherCots != null && !companyotherCots.isEmpty()) {
            List<DefaultRecord.Contact> contacts = new ArrayList<>();
            companyotherCots.forEach(companyotherCot -> {
                contacts.add(buildContactInfo(companyotherCot, language));
            });
            return contacts;
        }
        return null;
    }

    private WlparamsWlp findSearchwlparamsWlp(Set<WlparamsWlp> wlparamsWlp, String paramSearch) {
        return wlparamsWlp.stream().filter(wlparamsWlp1 -> {
            return wlparamsWlp1.getId().getWlpCode().equals(paramSearch);
        }).findFirst().orElse(null);
    }

    private DefaultRecord.Contact buildContactInfo(CompanyCom companyCom, Constants.LANGUAGES_CODE language) {
        return new DefaultRecord.Contact("Head of office",
                new DefaultRecord.Address(
                        StringUtils.hasText(companyCom.getComAddress1()) ? companyCom.getComAddress1() : null,
                        StringUtils.hasText(companyCom.getComAddress2()) ? companyCom.getComAddress2() : null,
                        (companyCom.getComCity() != null) ? LibraryCommons.buildCityInfo(companyCom.getComCity(), language) : null,
                        StringUtils.hasText(companyCom.getComPostalcode()) ? companyCom.getComPostalcode() : null,
                        StringUtils.hasText(companyCom.getComPhone()) ? companyCom.getComPhone() : null,
                        StringUtils.hasText(companyCom.getComEmail()) ? companyCom.getComEmail() : null,
                        StringUtils.hasText(companyCom.getComOfficehours()) ? companyCom.getComOfficehours() : null
                ));
    }

    private DefaultRecord.Contact buildContactInfo(CompanyotherCot companyotherCot, Constants.LANGUAGES_CODE language) {
        return new DefaultRecord.Contact(companyotherCot.getCotName(),
                new DefaultRecord.Address(
                        StringUtils.hasText(companyotherCot.getCotAddress1()) ? companyotherCot.getCotAddress1() : null,
                        StringUtils.hasText(companyotherCot.getCotAddress2()) ? companyotherCot.getCotAddress2() : null,
                        (companyotherCot.getCotCity() != null) ? LibraryCommons.buildCityInfo(companyotherCot.getCotCity(), language) : null,
                        StringUtils.hasText(companyotherCot.getCotPostalcode()) ? companyotherCot.getCotPostalcode() : null,
                        StringUtils.hasText(companyotherCot.getCotPhone()) ? companyotherCot.getCotPhone() : null,
                        StringUtils.hasText(companyotherCot.getCotEmail()) ? companyotherCot.getCotEmail() : null,
                        StringUtils.hasText(companyotherCot.getCotOfficehours()) ? companyotherCot.getCotOfficehours() : null
                ));
    }

    private DefaultRecord.Logo buildLogo(CompanyCom companyCom) {
        return new DefaultRecord.Logo(
                companyCom.getComLogoheader(),
                companyCom.getComLogofooter());
    }

    private Set<WlparamsWlp> findWslParamType(Set<WlparamsWlp> wlparamsWlps, Constants.WLPARAMS param) {
        return wlparamsWlps.stream().filter(wlparamsWlp1 -> {
            return wlparamsWlp1.getId().getWlpKey().equals(param.code);
        }).collect(Collectors.toSet());
    }
}
