package computerbuildersystemusingtheBuilderPattern;

//Test
public class ComputerBuilderTest {
	public static void main(String[] args) {
		ComputerBuilder builder = new GamingComputerBuilder();
		ComputerAssembler assembler = new ComputerAssembler(builder);

		assembler.constructComputer();
		Computer computer = builder.getResult();

		System.out.println(computer);
	}
}