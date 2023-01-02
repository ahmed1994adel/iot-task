package com.example.iot.service;

import com.example.iot.entity.Devices;
import com.example.iot.repository.DevicesRepository;
import com.example.iot.response.Response;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DevicesService {

    List<Devices> getAllDevices();

    Response addDevice(Devices device);

    Response updateDevice(Devices device);

    Response removeDevice(Integer deviceId);

    Response listDevice();

}
