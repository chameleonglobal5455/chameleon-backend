package com.chameleonglobal.chameleonsetcacheevent.domain;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CityCit;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.City;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Company;
import com.google.gson.Gson;
import com.nimbusds.jose.shaded.gson.internal.LinkedTreeMap;

import java.lang.reflect.Type;
import java.util.Map;

public class LibraryCommons {

    public static Roles buildRoles(LinkedTreeMap<String, LinkedTreeMap<String, String>> linkedTreeMapLinkedTreeMap) {
        Gson gson = new Gson();
        Type type = com.google.gson.reflect.TypeToken.getParameterized(Map.class, String.class, String.class).getType();
        String jsonString = gson.toJson(linkedTreeMapLinkedTreeMap, type);
        Roles roles = gson.fromJson(jsonString, Roles.class);
        return roles;
    }

    public static City buildCityCit(CityCit cityCit, String companyId) {
        if (cityCit == null)
            return null;

        return new City(
                cityCit.getId().toString(),
                companyId,
                cityCit.getCitNameEn(),
                cityCit.getCitNameEs(),
                cityCit.getCitNameFr(),
                cityCit.getCitNameIt(),
                cityCit.getCitNamePt(),
                cityCit.getCitStateProviceEn(),
                cityCit.getCitStateProviceEs(),
                cityCit.getCitStateProviceFr(),
                cityCit.getCitStateProviceIt(),
                cityCit.getCitStateProvicePt(),
                cityCit.getCitLongitude(),
                cityCit.getCitLatitude(),
                new City.Country(
                        cityCit.getCitCountry().getCtrIso2(),
                        cityCit.getCitCountry().getCtrNameEn(),
                        cityCit.getCitCountry().getCtrNameEs(),
                        cityCit.getCitCountry().getCtrNameFr(),
                        cityCit.getCitCountry().getCtrNameIt(),
                        cityCit.getCitCountry().getCtrNamePt()
                )
        );
    }

}
