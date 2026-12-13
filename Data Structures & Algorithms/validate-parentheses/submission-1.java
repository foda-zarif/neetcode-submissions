class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> hashMap = new HashMap();
        hashMap.put(')','(');
        hashMap.put(']','[');
        hashMap.put('}','{');
        Stack<Character> stack = new Stack();

    for(char c : s.toCharArray())
    {
        if(hashMap.containsKey(c))
        {
            if(stack.isEmpty()||stack.peek() != hashMap.get(c))
                return false;
            
            stack.pop();
        }else { 
            stack.push(c);
        }
    }
    if(stack.isEmpty())
        return true;
    else return false;
        
        
    }
}
