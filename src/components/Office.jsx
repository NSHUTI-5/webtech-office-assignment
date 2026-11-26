import React, { useState, useEffect } from 'react';
import axios from 'axios';

function Office() {
    const [officeName, setOfficeName] = useState('');
    const [officeNumber, setOfficeNumber] = useState('');
    const [offices, setOffices] = useState([]);
    const [searchTerm, setSearchTerm] = useState('');

    useEffect(() => {
        fetchOffices();
    }, []);

    async function fetchOffices() {
        try {
            const response = await axios.get("http://localhost:8082/api/office/all");
            setOffices(response.data);
        } catch (error) {
            console.error(error);
            alert("Failed to load offices");
        }
    }

    async function saveOffice() {
        try {
            const response = await axios.post("http://localhost:8082/api/office/save", {
                name: officeName,
                officeNumber: parseInt(officeNumber)
            });

            if (response.status === 201 || response.status === 200) {
                alert("Saved successfully");
                setOfficeName('');
                setOfficeNumber('');
                fetchOffices();
            } else {
                alert("Office was not saved successfully");
            }
        } catch (error) {
            console.error(error);
            if (error.response && error.response.data) {
                alert("Error: " + JSON.stringify(error.response.data));
            } else {
                alert("Office was not saved successfully");
            }
        }
    }

    async function deleteOffice(number) {
        if (!window.confirm("Are you sure you want to delete office number " + number + "?")) return;

        try {
            const response = await axios.delete("http://localhost:8082/api/office/delete/number/" + number);

            if (response.status === 200) {
                alert(response.data);
                fetchOffices();
            } else {
                alert("Office was not deleted");
            }
        } catch (error) {
            console.error(error);
            alert("Office was not deleted");
        }
    }

    const filteredOffices = offices.filter((office) => {
        const searchLower = searchTerm.toLowerCase();
        return (
            office.name.toLowerCase().includes(searchLower) ||
            office.officeNumber.toString().includes(searchTerm)
        );
    });

    return (
        <div>
            <h1>SAVE OFFICE</h1>

            <label>OFFICE NAME:</label>
            <input
                type="text"
                value={officeName}
                onChange={(e) => setOfficeName(e.target.value)}
            />
            <br />

            <label>OFFICE NUMBER:</label>
            <input
                type="text"
                value={officeNumber}
                onChange={(e) => setOfficeNumber(e.target.value)}
            />
            <br />

            <button onClick={saveOffice}>SAVE</button>

            <hr />

            <h2>ALL OFFICES</h2>
            
            <label>Search by Name or Number: </label>
            <input 
                type="text" 
                placeholder="Type to search..." 
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
            />
            
            <br /><br />

            <table border="1" cellPadding="10">
                <thead>
                    <tr>
                        <th>Office Name</th>
                        <th>Office Number</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {filteredOffices.length > 0 ? (
                        filteredOffices.map((office) => (
                            <tr key={office.officeNumber}>
                                <td>{office.name}</td>
                                <td>{office.officeNumber}</td>
                                <td>
                                    <button onClick={() => alert("Update will be implemented next class!")} style={{ marginRight: "10px" }}>
                                        Update
                                    </button>
                                    <button 
                                        onClick={() => deleteOffice(office.officeNumber)} 
                                        style={{ backgroundColor: "red", color: "white" }}
                                    >
                                        Delete
                                    </button>
                                </td>
                            </tr>
                        ))
                    ) : (
                        <tr>
                            <td colSpan="3" style={{ textAlign: "center" }}>No offices found</td>
                        </tr>
                    )}
                </tbody>
            </table>
        </div>
    );
}

export default Office;