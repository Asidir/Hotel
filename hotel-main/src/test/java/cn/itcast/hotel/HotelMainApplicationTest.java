package cn.itcast.hotel;

import cn.itcast.hotel.service.IHotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HotelMainApplicationTest {

    @Autowired
    private IHotelService hotelService;

//    @Test
//    void contextLoads() {
//        Map<String, List<String>> filters = hotelService.filters(params);
//        System.out.println( filters);
//    }
}