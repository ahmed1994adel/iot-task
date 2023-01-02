package com.example.iot;

import com.example.iot.controller.DevicesController;
import com.example.iot.entity.Devices;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc //need this in Spring Boot test
public class APIControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    public void listDevices() throws Exception {
        String uri = "http://localhost:2030/api/v1/device/list";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);
    }

    @Test
    public void addDevice() throws Exception {

        String uri = "http://localhost:2030/api/v1/device/add";

        Devices device = new Devices();
        device.setTemperature(-1);
        device.setStatus("READY");
        device.setUnique_code(1234567);

        ObjectMapper objectMapper = new ObjectMapper();
        String x=  objectMapper.writeValueAsString(device);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(x)).andReturn();

        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);

    }

    @Test
    public void updateDevice() throws Exception {

        String uri = "http://localhost:2030/api/v1/device/update";

        Devices device = new Devices();

        device.setId(9);
        device.setTemperature(-1);
        device.setStatus("READY");
        device.setUnique_code(1234567);

        ObjectMapper objectMapper = new ObjectMapper();
        String x=  objectMapper.writeValueAsString(device);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.put(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(x)).andReturn();

        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);

    }

    @Test
    public void removeDevice() throws Exception {

        String uri = "http://localhost:2030/api/v1/device/remove/9";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.delete(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);

    }

    @Test
    public void configDevice() throws Exception {

        String uri = "http://localhost:2030/api/v1/config/DCS/9";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.put(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);

    }
}