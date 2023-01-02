package com.example.iot.controller;

import com.example.iot.entity.Devices;
import com.example.iot.response.Response;
import com.example.iot.service.DevicesService;
import com.example.iot.service.DevicesServiceImpl;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * author by @Ahmed Adel
 */
@Slf4j
@RestController
@RequestMapping(path = {"api/v1/device"})
@Tag(name = "Devices", description = "Devices API's")
public class DevicesController {

    @Autowired
    DevicesServiceImpl devicesService;

    @Operation(summary = "add device ", description = "", tags = { "Devices" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    private ResponseEntity<Response<Devices>> addDevice(@RequestBody Devices device) {

        Response resp = new Response();

        try {
            resp = devicesService.addDevice(device);

            if(resp.getStatus_code() == 200){
                return ResponseEntity.status(HttpStatus.OK).body(resp);
            }
            else  if(resp.getStatus_code() == 400){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
            }
            else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
            }
        }
        catch (Exception e){

            log.error("error in add device: "+e);
            resp = new Response("INTERNAL_SERVER_ERROR",500,null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }

    @Operation(summary = "remove device ", description = "", tags = { "Devices" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in removing")
    })
    @RequestMapping(value = "/remove/{deviceId}", method = RequestMethod.DELETE)
    private ResponseEntity<Response<?>> removeDevice(@PathVariable Integer deviceId) {

        Response resp = new Response();

        try {
            resp = devicesService.removeDevice(deviceId);

            if(resp.getStatus_code() == 200){
                return ResponseEntity.status(HttpStatus.OK).body(resp);
            }
            else if(resp.getStatus_code() == 404){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
            }
            else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
            }
        }
        catch (Exception e){

            log.error("error in remove device: "+e);
            resp = new Response("INTERNAL_SERVER_ERROR",500,null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }

    @Operation(summary = "update device ", description = "", tags = { "Devices" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    private ResponseEntity<Response<Devices>> updateDevice(@RequestBody Devices device) {

        Response resp = new Response();

        try {
            resp = devicesService.updateDevice(device);

            if(resp.getStatus_code() == 200){
                return ResponseEntity.status(HttpStatus.OK).body(resp);
            }
            else  if(resp.getStatus_code() == 400){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
            }
            else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
            }
        }
        catch (Exception e){
            log.error("error in update device: "+e);
            resp = new Response("INTERNAL_SERVER_ERROR",500,null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }

    @Operation(summary = "list device ", description = "", tags = { "Devices" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    private ResponseEntity<Response<List<Devices>>> listDevice() {

        Response resp = new Response();

        try {
            resp = devicesService.listDevice();
            return ResponseEntity.status(HttpStatus.OK).body(resp);

        }
        catch (Exception e){
            log.error("error in list device: "+e);
            resp = new Response("INTERNAL_SERVER_ERROR",500,null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
    }
}