package miniproject;

import java.util.List;

public abstract class DataSource {
	protected String filePath;
	public DataSource(String filePath) {this.filePath = filePath;}
	public abstract List <MnistImage> readData() throws MnistIOException;
	public abstract void writeData(List<MnistImage>Data) throws MnistIOException;
	public String getFilePath() {return filePath;}
	public void writeData(List<MnistImage> images) throws Exception {
		// TODO Auto-generated method stub
		
	}

}
