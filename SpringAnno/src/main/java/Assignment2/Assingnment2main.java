/*Assignment 2: Education Management System
Scenario: An educational institute provides different modes of teaching, such as Online
Teaching, Offline Teaching and Hybrid Teaching.
Requirements:
1. Create an interface TeachingService.
2. Implement three classes:
o OnlineTeachingService
o OfflineTeachingService
o HybridTeachingService
3. Register all classes as Spring Beans.

4. Use @Qualifier to inject a specific teaching service into StudentController.
5. Display the teaching mode and its details.
Expected Output: Select and display the required teaching mode using @Qualifier.
*/
package Assignment2;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Assingnment2main {
	public static void main(String x[])
	{
		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(TestConfig.class);
		StudentController sc=(StudentController)a.getBean("sc");
		sc.show();
		a.close();
		
	}

}
