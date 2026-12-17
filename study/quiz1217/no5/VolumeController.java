package quiz1217.no5;

// volume	    음량	현재 음량 저장
// initialVolume	초기 음량	처음 설정할 음량
// amount	      양	증가하거나 감소할 음량
// increase()	증가	음량 올리기
// decrease()	감소	음량 내리기
// getVolume()	음량 가져오기	현재 음량 반환
public class VolumeController {
	private int volume;

	public VolumeController(int initialVolume) {
		this.volume = initialVolume;
	}

	public void increase(int amount){
		if(amount <= 0) {
			return;
		}

		volume += amount;

		if(volume > 10){
			volume = 10;
		}
	}
	public void decrease(int amount){
		if(amount <= 0){
			return;
		}
		volume -= amount;

		if(volume < 0){
			volume = 0;
		}
	}

	public int getVolume(){
		return volume;
	}
}
