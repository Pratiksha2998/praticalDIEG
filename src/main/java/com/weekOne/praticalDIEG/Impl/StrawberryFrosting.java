package com.weekOne.praticalDIEG.Impl;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component("StrawberryF")
public class StrawberryFrosting implements Frosting{
    @Override
    public void getFrostingType() {
        System.out.println("Strawberry Frosting");
    }
}
