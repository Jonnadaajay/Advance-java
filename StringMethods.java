class StringMethods
{
public static void main(String args[])
{
String s="Welcome ";
//Case Conversion
System.out.println("Uppercase:"+s.toUpperCase());
System.out.println("Lowercase:"+s.toLowerCase());
//WhiteSpace removal
System.out.println("Trimmed:"+s.trim());
//check start and end
System.out.println("Starts with'l':"+s.startsWith("l"));
System.out.println("Ends with'e':"+s.endsWith("e"));
//Character access
System.out.println("charAt(0):"+s.charAt(0));
System.out.println("charAt(4):"+s.charAt(4));
//Index search
System.out.println("First indes of'e':"+s.indexOf('e'));
System.out.println("Last index of'e':"+s.lastIndexOf('e'));
//Length of the string
System.out.println("Length:"+s.length());
//Replace
System.out.println("Replace e to y:"+s.replace("e","y"));
//substring
System.out.println("sunstring(0,4):"+s.substring(0,4));
//Equalscheck
System.out.println("charAt(0):"+s.charAt(0));String s1="welcome";
System.out.println("Equals:"+s.equals(s1));
System.out.println("EqualsIgonore case:"+s.equalsIgnoreCase(s1));
//Contains
System.out.println("contains 'ome':"+s.contains("ome"));
//isEmpty
String s3="";
System.out.println("Is empty String:"+s3.isEmpty());
//Concat
System.out.println("concatination(0):"+s.concat("java"));
}
}
