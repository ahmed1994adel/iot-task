package com.example.iot.service;

import com.example.iot.response.Response;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public interface ConfigService {

    Response configDevice(Integer deviceId);
}
