package pratyush.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class dataReader {
	
	public List<HashMap<String, String>> getjsonDataToMap() throws IOException
	{
		//json file covert in String format
		String jsonContent =FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\pratyush\\data\\purchaseOrder.json"));
		//String to HashMap
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() { });
		return data;
		
		// {map map}
		
		
	}

}
