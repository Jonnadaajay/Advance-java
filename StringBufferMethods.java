class StringBufferMethods
{
public static void main(String args[])
{
StringBuffer sb=new StringBuffer("Welcome");
sb.append(" Java");
System.out.println("After append:"+sb);
sb.insert(8," To");
System.out.println("After insert:"+sb);
sb.setCharAt(4,'a');
System.out.println("After setCharAt:"+sb);
sb.delete(0,7);
System.out.println("After delete:"+sb);
sb.replace(0,4,"Hello");
System.out.println("After replace:"+sb);
sb.reverse();
System.out.println("After reverse:"+sb);
System.out.println("Length:"+sb.length());
}
}