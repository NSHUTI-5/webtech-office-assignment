import React from 'react'; 
import LibralyButton from './LibralyButton'

function LibralyMain() {

    const [count, setCount] = React.useState(0);

    function incrementNumber() {
        setCount(count + 1);
        console.log("this is the increment value"+count);

    }

    return (
        <div> <main>
            
            <h2> WELCOMING PAGE</h2>
            <LibralyButton buttonlabel="increment" buttonAction={incrementNumber} />
            <div> Increment value is {count}</div>

            </main>
            </div>

          
    
    )

  

    
}
export default LibralyMain;