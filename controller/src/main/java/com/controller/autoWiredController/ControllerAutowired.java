package com.controller.autoWiredController;

import com.controller.AutowiredService.ServiceAutowired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ControllerAutowired {
    //field injection  (*)
//    @Autowired
    private ServiceAutowired serviceAutowired;

//    @Autowired   //constructor injection

    public ControllerAutowired(ServiceAutowired serviceAutowired) {
        this.serviceAutowired = serviceAutowired;
    }

    //Setter injection
//    @Autowired
//    public void setServiceAutowired(ServiceAutowired serviceAutowired) {
//        this.serviceAutowired = serviceAutowired;
//    }

    public String getController(){
        return serviceAutowired.getService();
    }
}
