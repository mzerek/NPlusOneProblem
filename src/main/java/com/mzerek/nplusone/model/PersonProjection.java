package com.mzerek.nplusone.model;

import java.util.List;

public interface PersonProjection {

    String getUsername();

    List<AddressProjection> getAddresses();


    interface AddressProjection {
        String getStreet();
        String getZipcode();
        String getCity();
    }
}
