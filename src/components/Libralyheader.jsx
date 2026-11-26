import React from 'react';
import { Link } from 'react-router-dom';

function Libralyheader() {
    return (
        <header>
            <h1>Welcome to libralyMangementSystem</h1>

            <nav>
                <Link to="/main" style={{ paddingRight: '10px' }}>DASHBOARD</Link>
                <Link to="/" style={{ paddingRight: '10px' }}>LOGIN</Link>
                <Link to="/office" style={{ paddingRight: '10px' }}>OFFICE</Link>
            </nav>
        </header>
    );
}

export default Libralyheader;