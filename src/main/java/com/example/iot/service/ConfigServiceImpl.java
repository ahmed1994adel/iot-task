package com.example.iot.service;

import com.example.iot.entity.Devices;
import com.example.iot.helper.Helper;
import com.example.iot.repository.DevicesRepository;
import com.example.iot.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.function.ServerRequest;

import java.util.Optional;

@Service
@Slf4j
public class ConfigServiceImpl implements ConfigService {

    @Autowired
    DevicesRepository devicesRepository;

    @Autowired
    Helper helper;

    @Override
    public Response configDevice(Integer deviceId) {

        Response resp = new Response();

        Optional<Devices> device = devicesRepository.findById(deviceId);

        if(device.isPresent())
        {
            try {
                Integer value = helper.randomValue();

                device.get().setTemperature(value);
                device.get().setStatus("ACTIVE");

                devicesRepository.save(device.get());

                resp = new Response("configured",200,device);

            }
            catch (Exception e){
                log.error("error in config device on DB: "+e);
                resp = new Response("error in configure device on DB, please check logs",500,null);
            }

        }else{
            resp = new Response("device not found",404,null);
        }
        return resp;
    }
}
