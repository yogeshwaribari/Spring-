package Assignment4;

import org.springframework.stereotype.Component;

@Component("fur")
public class FurnitureProduction implements Production{

	@Override
	public void product() {
		System.out.println("Furniture product");
		
	}

}
