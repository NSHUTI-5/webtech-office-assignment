import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom'; 
function LibralyLogin() {
    const [UserName, setUserName] = useState("");
    const [Password, setPassword] = useState("");
    
    const navigate = useNavigate(); 

    function logincheck() {
        
        if (UserName === "" || Password === "") {
            alert("Please enter a username and password!");
            return;
        }

        alert("Welcome " + UserName + "! You have successfully logged in.");
        
        
        navigate("/main"); 
    }

    return (
        <div style={{ textAlign: 'center', marginTop: '50px' }}>
            <h1>SIGN IN</h1>
            
            <label> UserName: </label>
            <input type='text' placeholder='Enter your username' onChange={e => setUserName(e.target.value)} />
            <br /><br />
            
            <label> Password: </label>
            <input type='password' placeholder='Enter your password' onChange={e => setPassword(e.target.value)} />
            <br /><br />

            <button onClick={logincheck}>LOGIN</button>
            
            <br /><br />
            <Link to="/signup">
                <button>Don't you have an account?</button>
            </Link>
        </div>
    );
}

export default LibralyLogin;