package employee.managment.system.helper;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;



import lombok.extern.log4j.Log4j2;




/**
 * AuthFeatureImpl.
 *
 */
@Component("AuthorizationHelper")
@Log4j2
public class AuthorizationHelper {

//  @Autowired
//  private RestTemplate restTemplate;
  
  @Value("${authentication.server.login.url}")
  private String authLoginUrl;

  /**
   * Method to validate token.

   * @return HttpEntity
   */
  public HttpEntity<LoginResponse> validateToken(final String token) {
    
	  if (StringUtils.hasText(token)) {
      
	  final String validateUrl = authLoginUrl;

	    final HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      headers.add("Authorization", token);

      final HttpEntity<String> entity = new HttpEntity<>(headers);

      try {
        
    	  RestTemplate restTemplate = new RestTemplate();
    	  return restTemplate.exchange(validateUrl, HttpMethod.GET, 
    			                                 entity, LoginResponse.class);
      } catch (Exception e) {
        
    	return null;
      }
    } else {
      log.info("Please Relogin!");
      return null;
    }
  }
} // End of AuthHelper.