package computerbuildersystemusingtheBuilderPattern;

// Concrete Builder
class GamingComputerBuilder implements ComputerBuilder {
	private Computer computer;
	public GamingComputerBuilder() {
		computer = new Computer();
	}
	@Override
	public void buildCPU() {
		computer.setCPU("High-end Gaming CPU");
	}
	@Override
	public void buildRAM() {
		computer.setRAM("32GB Gaming RAM");
	}
	@Override
	public void buildStorage() {
		computer.setStorage("2TB NVMe SSD");
	}
	@Override
	public void buildGPU() {
		computer.setGPU("High-end Gaming GPU");
	}
	@Override
	public void buildPowerSupply() {
		computer.setPowerSupply("850W Power Supply");
	}
	@Override
	public Computer getResult() {
		return computer;
	}
}
