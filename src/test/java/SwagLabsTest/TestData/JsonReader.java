package SwagLabsTest.TestData;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReader {
	
	public List<HashMap<String, String>> getJsonData() throws IOException
	{
		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"/src/test/java/SwagLabsTest/TestData/PurchaseOrder.json"),StandardCharsets.UTF_8);
		//StandardCharsets.UTF_8 --> Encoding Format
		
		//String to hashmap --> Jackson databind
		ObjectMapper mapper = new ObjectMapper();
		
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
			
		});
		
		return data;
		
		//the above function will create a hashmap based on the number of indexes we have in the json file and will convert it into the list
				
		
	}

}
