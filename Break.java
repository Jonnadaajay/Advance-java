import java.util.*;
class Break
{
public static void main(String args[])
{
// Example: Using continue and break in a loop

for (int i = 1; i <= 5; i++) {
if (i == 5) 
continue; 
System.out.print(i);
}
System.out.println();
for (int i = 1; i <= 5; i++){
if (i == 5) 
break; 
System.out.print(i);
}
}
}