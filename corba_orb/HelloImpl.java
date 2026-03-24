import HelloApp.*;
import org.omg.CORBA.*;
class HelloImpl extends HelloPOA
{
    private ORB orb;
    public void setORB(ORB orb_val)
    {
        orb = orb_val;
    }
    public String sayHello()
    {
        return "Hello World from CORBA Server!";
    }
    public void shutdown()
    {
        orb.shutdown(false);
    }
}
