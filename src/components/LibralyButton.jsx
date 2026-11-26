import React from 'react';

function LibralyButton(props){



return (
    <div>

<div><button onClick={props.buttonAction}>{props.buttonlabel}</button></div>

</div>

);

}

export default LibralyButton;