package sujit;

class Animal{
	public void sound() {
		System.out.println(false);
	}
}
interface Playable{
	public void play();
}
class Dog extends Animal implements Playable{
	@Override
	public void sound() {
		System.out.println("Dog makes a sound: Woof");
	}

	@Override
	public void play() {
		System.out.println("Dog can play: Yes");
		
	}
}
public class QQ4 {
	public static void main(String []args) {
		Dog dd=new Dog();
		dd.sound();
		dd.play();
	}

}

