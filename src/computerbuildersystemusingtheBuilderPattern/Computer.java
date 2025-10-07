package computerbuildersystemusingtheBuilderPattern;

class Computer {
	private String CPU;
	private String RAM;
	private String storage;
	private String GPU;
	private String powerSupply;
	public void setCPU(String CPU) { this.CPU = CPU; }
	public void setRAM(String RAM) { this.RAM = RAM; }
	public void setStorage(String storage) { this.storage = storage; }
	public void setGPU(String GPU) { this.GPU = GPU; }
	public void setPowerSupply(String powerSupply) { this.powerSupply = powerSupply; }
	@Override
	public String toString() {
		return "Computer{" +
				"CPU='" + CPU + '\'' +
				", RAM='" + RAM + '\'' +
				", storage='" + storage + '\'' +
				", GPU='" + GPU + '\'' +
				", powerSupply='" + powerSupply + '\'' +
				'}';
	}
}
