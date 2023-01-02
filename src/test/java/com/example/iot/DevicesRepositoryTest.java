package com.example.iot;

import com.example.iot.entity.Devices;
import com.example.iot.repository.DevicesRepository;
import com.example.iot.service.DevicesServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=validate"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class DevicesRepositoryTest {

    @Autowired
    DevicesRepository devicesRepository;

    //@Mock
    private DevicesServiceImpl devicesServiceImpl;

    @BeforeEach
    void setUp()
    {
        this.devicesServiceImpl = new DevicesServiceImpl(devicesRepository);
    }

    @Test
    void getAllDevices()
    {
        devicesServiceImpl.getAllDevices();
        verify(devicesRepository).findAll();
    }

    @Test
    public void find_by_unique_code_add() {

        Boolean test = devicesRepository.isDeviceExitsByUniqueId_Add(1234567);
        assertThat(test).isEqualTo(true);

    }

    @Test
    public void find_by_unique_code_update() {

        Boolean test = devicesRepository.isDeviceExitsByUniqueId_Update(1234567,1);
        assertThat(test).isEqualTo(true);
    }

    @Test
    public void list_devices_ready_for_sale() {

        List<Devices> test = devicesRepository.listDevicesReadyForSale();
        assertThat(test.size()).isGreaterThan(0);
    }


}
