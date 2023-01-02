package com.example.iot.controller;

import com.example.iot.entity.Devices;
import com.example.iot.response.Response;
import com.example.iot.service.ConfigService;
import com.example.iot.service.DevicesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * author by @Ahmed Adel
 */
@Slf4j
@RestController
@RequestMapping(path = {"api/v1/config"})
@Tag(name = "Config", description = "Config API's")
public class ConfigController {

    @Autowired
    ConfigService configService;

    @Operation(summary = "config device ", description = "", tags = { "Config" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/DCS/{deviceId}", method = RequestMethod.PUT)
    private ResponseEntity<Response<Devices>> configDevice(@PathVariable Integer deviceId) {

        Response resp = new Response();

        try {
            resp = configService.configDevice(deviceId);

            if(resp.getStatus_code() == 200){
                return ResponseEntity.status(HttpStatus.OK).body(resp);
            }
            else  if(resp.getStatus_code() == 404){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
            }
            else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
            }
        }
        catch (Exception e){

            log.error("error in config device: "+e);
            resp = new Response("INTERNAL_SERVER_ERROR",500,null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }
}
