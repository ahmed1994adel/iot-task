package com.example.iot.service;

import com.example.iot.entity.Devices;
import com.example.iot.helper.Helper;
import com.example.iot.repository.DevicesRepository;
import com.example.iot.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DevicesServiceImpl implements DevicesService{

    @Autowired
    DevicesRepository devicesRepository;

    @Autowired
    Helper helper;

    @Override
    public List<Devices> getAllDevices() {
        return devicesRepository.findAll();
    }

    @Override
    public Response addDevice(Devices device) {

        Response resp = new Response();
        if(device.getId() !=0){
            resp = new Response("device id shouldn't be with value in add",400,null);
            return resp;
        }

        String validate = helper.Validate(device,"add");

        if(validate.equals("valid")){
            try {
                device = devicesRepository.saveAndFlush(device);
                resp = new Response("success",200,device);
            }
            catch (Exception e){
                log.error("error in save device on DB: "+e);
                resp = new Response("error in save device on DB, please check logs",500,null);
            }

        }
        else{
            resp = new Response(validate,400,null);
        }

        return resp;
    }

    @Override
    public Response updateDevice(Devices device) {

        Response resp = new Response();
        if(device.getId() == 0){
            resp = new Response("device id should be with value in update",400,null);
            return resp;
        }

        String validate = helper.Validate(device,"update");

        if(validate.equals("valid")){
            try {
                device = devicesRepository.saveAndFlush(device);
                resp = new Response("success",200,device);
            }
            catch (Exception e){
                log.error("error in save device on DB: "+e);
                resp = new Response("error in save device on DB, please check logs",500,null);
            }

        }
        else{
            resp = new Response(validate,400,null);
        }

        return resp;
    }

    @Override
    public Response removeDevice(Integer deviceId) {

        Response resp = new Response();

        Optional<Devices> device = devicesRepository.findById(deviceId);

        if(device.isPresent())
        {
            try {
                devicesRepository.delete(device.get());
                resp = new Response("removed",200,null);

            }
            catch (Exception e){
                log.error("error in remove device on DB: "+e);
                resp = new Response("error in remove device on DB, please check logs",500,null);
            }

        }else{
            resp = new Response("device not found",404,null);
        }
        return resp;
    }

    @Override
    public Response listDevice() {

        Response resp = new Response();
        List<Devices> devices = devicesRepository.listDevicesReadyForSale();
        resp = new Response("list",200,devices);
        return resp;
    }

    public DevicesServiceImpl(DevicesRepository devicesRepository)
    {
        // this keyword refers to current instance
        this.devicesRepository = devicesRepository;
    }
}
