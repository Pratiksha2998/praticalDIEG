package com.weekOne.praticalDIEG.Impl;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component("ChochalateF")
public class ChochFrosting implements Frosting{
    @Override
    public void getFrostingType() {
        System.out.println("Chochalate Frosting");
    }
}
