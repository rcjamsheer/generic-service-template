package com.retailcloud.service.generic.commons;

import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Jamsheer
 * @Date 2/16/24
 * @Purpose:
 */
public class DataSelector {
    private static final Map<String, String> stateCodes = new HashMap<>();

    static {
        stateCodes.put("alabama", "AL");
        stateCodes.put("alaska", "AK");
        stateCodes.put("arizona", "AZ");
        stateCodes.put("arkansas", "AR");
        stateCodes.put("california", "CA");
        stateCodes.put("colorado", "CO");
        stateCodes.put("connecticut", "CT");
        stateCodes.put("delaware", "DE");
        stateCodes.put("florida", "FL");
        stateCodes.put("georgia", "GA");
        stateCodes.put("hawaii", "HI");
        stateCodes.put("idaho", "ID");
        stateCodes.put("illinois", "IL");
        stateCodes.put("indiana", "IN");
        stateCodes.put("iowa", "IA");
        stateCodes.put("kansas", "KS");
        stateCodes.put("kentucky", "KY");
        stateCodes.put("louisiana", "LA");
        stateCodes.put("maine", "ME");
        stateCodes.put("maryland", "MD");
        stateCodes.put("massachusetts", "MA");
        stateCodes.put("michigan", "MI");
        stateCodes.put("minnesota", "MN");
        stateCodes.put("mississippi", "MS");
        stateCodes.put("missouri", "MO");
        stateCodes.put("montana", "MT");
        stateCodes.put("nebraska", "NE");
        stateCodes.put("nevada", "NV");
        stateCodes.put("new hampshire", "NH");
        stateCodes.put("new jersey", "NJ");
        stateCodes.put("new mexico", "NM");
        stateCodes.put("new york", "NY");
        stateCodes.put("north carolina", "NC");
        stateCodes.put("north dakota", "ND");
        stateCodes.put("ohio", "OH");
        stateCodes.put("oklahoma", "OK");
        stateCodes.put("oregon", "OR");
        stateCodes.put("pennsylvania", "PA");
        stateCodes.put("rhode island", "RI");
        stateCodes.put("south carolina", "SC");
        stateCodes.put("south dakota", "SD");
        stateCodes.put("tennessee", "TN");
        stateCodes.put("texas", "TX");
        stateCodes.put("utah", "UT");
        stateCodes.put("vermont", "VT");
        stateCodes.put("virginia", "VA");
        stateCodes.put("washington", "WA");
        stateCodes.put("west virginia", "WV");
        stateCodes.put("wisconsin", "WI");
        stateCodes.put("wyoming", "WY");
    }

    static public String selectCountry(String country, Integer codeLength){
        if(StringUtils.isNotBlank(country)) {
            switch (country.toLowerCase().trim()) {
                case "unitedstates":
                case "united states":
                case "United states of america":
                case "United states america":
                case "usa":
                case "u s a":
                case "us":
                case "america":
                    if(codeLength == 3) {
                        return "USA";
                    } else if (codeLength == 2) {
                        return "US";
                    }

                case "canada":
                case "ca":
                case "can":
                    if(codeLength == 3) {
                        return "CAN";
                    } else if (codeLength == 2) {
                        return "CA";
                    }
                default:
                    return StringUtils.left(country, codeLength);
            }
        }

        return null;
    }

    static public String selectState(String state, String countryCode, Integer codeLength) {
        if (StringUtils.isNotBlank(state) && StringUtils.isNotBlank(countryCode) && countryCode.equalsIgnoreCase("USA")) {
            switch (state.toLowerCase().trim()) {
                case "alabama":
                    return "AL";
                case "alaska":
                    return "AK";
                case "arizona":
                    return "AZ";
                case "arkansas":
                    return "AR";
                case "california":
                    return "CA";
                case "colorado":
                    return "CO";
                case "connecticut":
                    return "CT";
                case "delaware":
                    return "DE";
                case "florida":
                    return "FL";
                case "georgia":
                    return "GA";
                case "hawaii":
                    return "HI";
                case "idaho":
                    return "ID";
                case "illinois":
                    return "IL";
                case "indiana":
                    return "IN";
                case "iowa":
                    return "IA";
                case "kansas":
                    return "KS";
                case "kentucky":
                    return "KY";
                case "louisiana":
                    return "LA";
                case "maine":
                    return "ME";
                case "maryland":
                    return "MD";
                case "massachusetts":
                    return "MA";
                case "michigan":
                    return "MI";
                case "minnesota":
                    return "MN";
                case "mississippi":
                    return "MS";
                case "missouri":
                    return "MO";
                case "montana":
                    return "MT";
                case "nebraska":
                    return "NE";
                case "nevada":
                    return "NV";
                case "new hampshire":
                case "newhampshire":
                    return "NH";
                case "new jersey":
                case "newjersey":
                    return "NJ";
                case "new mexico":
                case "newmexico":
                    return "NM";
                case "new york":
                case "newyork":
                    return "NY";
                case "north carolina":
                case "northcarolina":
                    return "NC";
                case "north dakota":
                case "northdakota":
                    return "ND";
                case "ohio":
                    return "OH";
                case "oklahoma":
                    return "OK";
                case "oregon":
                    return "OR";
                case "pennsylvania":
                    return "PA";
                case "rhode island":
                case "rhodeisland":
                    return "RI";
                case "south carolina":
                case "southcarolina":
                    return "SC";
                case "south dakota":
                case "southdakota":
                    return "SD";
                case "tennessee":
                    return "TN";
                case "texas":
                    return "TX";
                case "utah":
                    return "UT";
                case "vermont":
                    return "VT";
                case "virginia":
                    return "VA";
                case "washington":
                    return "WA";
                case "west virginia":
                case "westvirginia":
                    return "WV";
                case "wisconsin":
                    return "WI";
                case "wyoming":
                    return "WY";
                default: {
                    String identifiedState = getStateName(state.toLowerCase());
                    return selectState(identifiedState, countryCode, codeLength);
                }
            }
        }
        return null;
    }

    public static String getStateName(String letters) {
        for (String state : stateCodes.keySet()) {
            if (containsAllLetters(state, letters, state)) {
                return state;
            }
        }
        return null;
    }
    public static String getStateName(String stateInput, String letters) {
        for (String state : stateCodes.keySet()) {
            if (containsAllLetters(stateInput, letters, state)) {
                return state;
            }
        }
        return null;
    }

    private static boolean containsAllLetters(String stateInput, String letters, String stateName) {
        char[] stateChars = stateName.toCharArray();
        for (char c : stateChars) {
            if (letters.indexOf(c) == -1 || stateInput.indexOf(c) == -1) {
                return false;
            }
        }
        return true;
    }
}
