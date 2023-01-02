package com.example.iot.repository;

import com.example.iot.entity.Devices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public interface DevicesRepository extends JpaRepository<Devices,Integer> {

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM Devices d where d.unique_code = ?1")
    Boolean isDeviceExitsByUniqueId_Add(Integer unique_code);

    @Query(value = "SELECT CASE WHEN COUNT(d) > 0 THEN TRUE ELSE FALSE END FROM Devices d where d.unique_code = ?1 and d.id <> ?2")
    Boolean isDeviceExitsByUniqueId_Update(Integer unique_code,Integer deviceId);

    @Query(value = "SELECT d FROM Devices d where d.status = 'ACTIVE' order by d.unique_code ASC")
    List<Devices> listDevicesReadyForSale();

    @Query(value = "SELECT d FROM Devices d where d.unique_code = ?1")
    Devices findDEV(Integer unique_code);

}
