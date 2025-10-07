package computerbuildersystemusingtheBuilderPattern;

//Builder
interface ComputerBuilder {
	void buildCPU();
	void buildRAM();
	void buildStorage();
	void buildGPU();
	void buildPowerSupply();
	Computer getResult();
}