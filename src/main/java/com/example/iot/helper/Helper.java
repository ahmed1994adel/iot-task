package com.example.iot.helper;

import com.example.iot.entity.Devices;
import com.example.iot.repository.DevicesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class Helper {

    @Autowired
    DevicesRepository devicesRepository;

    public String Validate(Devices device,String action){

        if(device.getUnique_code() == null){
            return "unique_code shouldn't be null";
        }

        if(device.getStatus() == null){
            return "status shouldn't be null";
        }

        if(device.getTemperature() == null){
            return "temperature shouldn't be null";
        }

        if(!device.getStatus().equals("ACTIVE") && !device.getStatus().equals("READY")){
            return "status should be (ACTIVE or READY) only";
        }

        if(device.getStatus().equals("READY")){
            if(device.getTemperature() != -1){
                return "temperature should be -1’C as status is READY";
            }
        }

        if(device.getStatus().equals("ACTIVE")){
            if(device.getTemperature() > 10 || device.getTemperature() < 0){
                return "temperature should be between (0’C to 10’C)";
            }
        }

        if(device.getUnique_code().toString().length() != 7){
            return "unique_code should be 7 digits";
        }

        if(action.equals("add")){
            if(devicesRepository.isDeviceExitsByUniqueId_Add(device.getUnique_code())){
                return "unique_code existed ib DB, it should be unique";
            }
        }
        if(action.equals("update")){
            Optional<Devices> check = devicesRepository.findById(device.getId());
            if(check.isPresent()){
                if(devicesRepository.isDeviceExitsByUniqueId_Update(device.getUnique_code(),device.getId())){
                    return "unique_code existed ib DB, it should be unique";
                }
            }
            else {
                return "device id not found in DB";
            }

        }

        return "valid";
    }

    public Integer randomValue(){
        Random random = new Random();
        return random.nextInt(10 - 0 + 1) + 0;
    }
}
