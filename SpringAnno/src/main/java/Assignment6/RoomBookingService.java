/*Assignment 6: Hotel Management System
Scenario: A hotel management application manages room booking services. Whenever the
application starts, the booking service should initialize its required resources.
Requirements:
1. Create a class RoomBookingService.
2. Register it as a Spring Bean.
3. Implement bean lifecycle methods using:
o @PostConstruct
o @PreDestroy
4. Create methods to:
o Initialize room availability.
o Display available rooms.
o Book a room.
o Release resources when the container closes.
5. Use Spring Annotation Configuration.
6. Display the complete Bean lifecycle execution sequence.
Expected Output: Students should understand how Spring initializes and destroys Beans
automatically.
*/
package Assignment6;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component("rb")
public class RoomBookingService implements InitializingBean,DisposableBean{

	public RoomBookingService() {
		System.out.println("Room object created");
	}
	@Override
	public void destroy() throws Exception {
		System.out.println("Displaying available rooms");
		
	}
	public void bookroom()
	{
		System.out.println("Booking room..");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Initializing room availability");
		
	}

	
}
