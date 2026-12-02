package com.logistream.backend.driver;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;
    @Transactional
    public DriverResponse createDrivers(CreateDriverRequest request){
        Driver driver=new Driver();
        driver.setName(request.name());
        driver.setPhone(request.phone());
        return DriverResponse.from(driverRepository.save(driver));
    }

    @Transactional(readOnly = true)
    public List<DriverResponse> getAllDrivers(){
        return driverRepository.findAll().stream().map(DriverResponse::from).toList();
    }
}
