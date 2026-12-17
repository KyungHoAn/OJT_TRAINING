package quiz1217.no5;

public class VolumeApp {
	public static void main(String[] args){
		VolumeController controller = new VolumeController(5);

		controller.increase(3);
		System.out.println("음량 : " + controller.getVolume());

		controller.increase(5);
		System.out.println("음량 : " + controller.getVolume());

		controller.decrease(20);
		System.out.println("음량 : " + controller.getVolume());


		controller.increase(-1);
		System.out.println("음량 : " + controller.getVolume());
	}
}
