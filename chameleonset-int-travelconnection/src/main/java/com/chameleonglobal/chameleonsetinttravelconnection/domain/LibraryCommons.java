package com.chameleonglobal.chameleonsetinttravelconnection.domain;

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

}
