public static List<Integer> circularArrayRotation(List<Integer> a, int k, List<Integer>queries) {
    for(int i=0;i<k;i++)
    {
        for(int j=a.size()-1;j>0;j--)
        {
            int temp=a.get(j);
            a.set(j, a.get(j-1));
            a.set(j-1, temp);
        }
    }
    ArrayList<Integer> liste = new ArrayList<>();
    for(Integer q:queries)
    {
        liste.add(a.get(q));

    }
    return liste;


}
//Score:9.33
//***********************************************************************************************
public static List<Integer> circularArrayRotation(List<Integer> a, int k, List<Integer>queries) {
    Queue<Integer>q=new LinkedList<>();
    List<Integer>l=new LinkedList<>();

    int length=a.size()-1;

    for(Integer ab:a)
    {
        q.add(ab);

    }
    for(int i=0;i<k*length;i++)
    {
        int x = q.remove();
        q.add(x);
    }
    while(!q.isEmpty())
    {
        l.add(q.element());
        q.remove();
    }
    List<Integer> f = new ArrayList<>();
    for(Integer d:queries)
    {
        f.add(l.get(d));
    }
    return f;

}
//Score:10.67

//************************************************************************************

public static List<Integer> circularArrayRotation(List<Integer> a, int k, List<Integer>queries) {
    for(int i=0;i<k;i++)
    {
        a.add(0,a.get(a.size()-1));
        a.remove(a.size()-1);
    }
    List<Integer> liste = new ArrayList<Integer>();
    for(Integer q:queries)
    {
        liste.add(a.get(q));
    }
    return liste;
}

//Score:20.00 , Status:Accepted

//**********************************************************************************************

public static List<Integer> permutationEquation(List<Integer> p)
{
    List<Integer> liste = new ArrayList<>();
    for(int i=1;i<=p.size();i++)
    {
        int x=p.indexOf(i)+1;
        int y=p.indexOf(x)+1;
        liste.add(y);
    }
    return liste;

}

//********************************************************************************************
static int jumpingOnClouds(int[] c, int k) {
    int energy = 100;
    int index = 0;
    for (int i = 0; i < c.length; i++) {
        index = (index + k) % c.length;
        if (c[index] == 1) {
            energy = energy - 3;
        } else {
            energy = energy - 1;
        }
        if (index == 0) {
            break;
        }
    }
    return energy;

}
//******************************************************************************************
public static int findDigits(int n)
{
    int x=0;
    int temp=n;
    int count=0;
    while(n>0)
    {
        x=n%10;
        if(x!=0 && temp%x==0)
        {
            count=count+1;
        }
        n=n/10;

    }
    return count;

}
//*****************************************************************************************

public static String appendAndDelete(String s, String t, int k)
{

    int i=0;
    int a=0;
    while(i!=s.length() && i!=t.length() && s.charAt(i)==t.charAt(i))
    {
        i=i+1;
    }
    if(s.length()>t.length())
    {
        int x=s.length()-i;
        int y=t.length()-i;
        a=x+y;
    }
    if(s.length()==t.length())
    {
        a=2*s.length()+1;
    }

    if(a==k)
    {
        return "Yes";
    }
    return "No";

}
//Score:7.27Status:Wrong Answer
//*********************************************************************************

public static String appendAndDelete(String s, String t, int k)
{

    int i=0;
    int a=0;

    while(i!=s.length() && i!=t.length() && s.charAt(i)==t.charAt(i))
    {
        i=i+1;
    }
    int x=s.length()-i;
    int y=t.length()-i;
    a=x+y;

    if(a==k)
    {
        return "Yes";
    }
    else if(a>k)
    {
        return "No";
    }
    else if(s.length()+t.length()<=k)
    {
        return "Yes";

    }
    else if((k-a)%2==0)
    {
        return "Yes";
    }

    else
    {
        return "No";
    }


}
//Score:20.00Status:Accepted
