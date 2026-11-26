import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';

function LibralySignup() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    function handleSignup(e) {
        e.preventDefault();
        alert("Account created for " + email + "! Please log in.");
        navigate("/"); 
    }

    return (
        <div style={{ textAlign: 'center', marginTop: '50px' }}>
            <h1>CREATE AN ACCOUNT</h1>
            <form onSubmit={handleSignup}>
                <label>Email: </label>
                <input type='email' placeholder='Enter your email' onChange={e => setEmail(e.target.value)} required />
                <br /><br />
                <label>Password: </label>
                <input type='password' placeholder='Create a password' onChange={e => setPassword(e.target.value)} required />
                <br /><br />
                <button type='submit'>SIGN UP</button>
            </form>
            
            <br />
            <Link to="/">
                <button>Back to Login</button>
            </Link>
        </div>
    );
}

export default LibralySignup;