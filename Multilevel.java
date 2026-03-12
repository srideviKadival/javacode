package Inheritance;
class p1
{
static void login()
{
	System.out.println("Welcome to Work");
}
}
class p2 extends p1
{
static void logout()
{
	System.out.println("Have a nice day");

}
}
public class Multilevel extends p2
{
public static void main(String[] args)
{
	login();
	logout();
}
}
