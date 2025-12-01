package com.weekOne.praticalDIEG.Impl;

import org.springframework.stereotype.Component;

@Component("StrawberryS")
public class StrawberrySyrup implements Syrup{
    @Override
    public void getSyrupType() {
        System.out.println("Strawberry Syrup");
    }
}
