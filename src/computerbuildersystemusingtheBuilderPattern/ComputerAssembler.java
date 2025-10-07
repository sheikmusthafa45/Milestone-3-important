package computerbuildersystemusingtheBuilderPattern;

// Director
class ComputerAssembler {
	private ComputerBuilder builder;
	public ComputerAssembler(ComputerBuilder builder) {
		this.builder = builder;
	}
	public void constructComputer() {
		builder.buildCPU();
		builder.buildRAM();
		builder.buildStorage();
		builder.buildGPU();
		builder.buildPowerSupply();
	}
}