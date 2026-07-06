
const bookJsonStaticData =
{
    title: "Harry Potter",
    author: "J. K. Rowling",
    genre: "Science!!!",
    publicationYear: 1997,
    available: true
};

const updatedBookJsonData = {
    title: "Harry Potter",
    author: "Joanne Rowling",
    genre: "Fantasy",
    publicationYear: 1997,
    available: true
};

    //loading current user status
async function loadCurrentUser()
{
    const response = await fetch("/api/auth/me");
    const user = await response.json();

    document.getElementById("currentUser").textContent = `Your Permission is set to: ${user.role}`;
}
loadCurrentUser();


//Send Post, Get, Put requests , and show output
async function sendRequest(method, url) {
    const options = { method };

    if (method === "POST") {
        options.headers = {
            "Content-Type": "application/json"
        };

        options.body = JSON.stringify(bookJsonStaticData);
    }

    if (method === "PUT")
    {
        options.headers = {"Content-Type": "application/json"};
        options.body = JSON.stringify(updatedBookJsonData);
    }

    const response = await fetch(url, options);
    const text = await response.text();

    let body = "No response body";

    if (text)
    {
        try
        {
            body = JSON.stringify(JSON.parse(text), null, 2);
        }
        catch
        {
            body = text;
        }
    }

    document.getElementById("resultInfoBlog").textContent = `Status: ${response.status} ${response.statusText}\n\n${body}`;
}


