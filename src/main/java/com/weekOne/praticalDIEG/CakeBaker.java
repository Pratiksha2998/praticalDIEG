package com.weekOne.praticalDIEG;

import com.weekOne.praticalDIEG.Impl.Frosting;
import com.weekOne.praticalDIEG.Impl.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CakeBaker {


    private final  Frosting frosting;


    private final Syrup syrup;

    public CakeBaker(Map<String, Frosting> frostingMap, Map<String, Syrup> syrupMap ,
                     @Value("${frosting.type}") String frostingType, @Value("${syrup.type}") String syrupType) {
        this.frosting = frostingMap.get(frostingType);
        this.syrup = syrupMap.get(syrupType);
    }

    public void bakeCake(){
        frosting.getFrostingType();
        syrup.getSyrupType();
    }
}
