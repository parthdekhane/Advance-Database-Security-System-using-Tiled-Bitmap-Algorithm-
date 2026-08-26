package client_operations;

public class Validator
{
    String isEmailIDValidated(String emailid)
    {
        String result="";
        
        if(emailid.isEmpty())
            result="Please Enter Email ID!!!";
        
        else if(!emailid.contains(".")&& !emailid.contains("@"))
            result=".and @ is missing in your email id!!!";
        
        else if(!emailid.contains("."))
            result=". and  is missing in your email id!!!";
        
        else if(!emailid.contains("@"))
            result="@ is missing in your email id!!!";
        
        else
            result="Perfect";
        
        return result;
    }
    
    public String isMobileNumValidated(String mobile_num)
    {
        String result="";
        
        if(mobile_num.isEmpty())
            result="Please Enter Mobile Number!!!";
        
        if(mobile_num.length()!=10)
            result="The Entered Number is not contains 10 digits!!!\n please re-enter this!!!";
        
        if(!isDigit(mobile_num))
            result="entered mobile number is not contains all digits \n please re-enter this!!!";
        
        else
            result="Perfect";
        
        return result;
    }
    
    boolean isDigit(String mobile_num)
    {
        boolean flag=false;
        try
        {
            Long.parseLong(mobile_num);
            flag=true;
        }
        catch(Exception e)
        {
            System.out.println("Exception at class Validator in function isDigit() "+e);
        }
        return flag;
    }
}