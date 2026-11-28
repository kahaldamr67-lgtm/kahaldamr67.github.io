const books = [
    { title: "Ocean Book", author: "Sylvia A. Earle", category: "Nature", price: 15, description: "Explore the oceans and marine life.", image: "Ocean.jpg" },
    { title: "Animals Book", author: "Danny k. john", category: "Nature", price: 12, description: "Discover different animals around the world.", image: "Animals.jpg" },
    { title: "Ocean Book 2", author: "David Attenborough & Colin Butfield", category: "Nature", price: 18, description: "Learn more about ocean life.", image: "Ocean3.jpg" },
    { title: "World Book", author: "Arnold Schwarzenegger", category: "Nature", price: 20, description: "Explore our amazing planet.", image: "World.jpg" },
    { title: "Ocean Book 3", author: "Yuri Boyka", category: "Nature", price: 16, description: "An introduction to marine ecosystems.", image: "Ocean5.jpg" },

    { title: "Mussolini", author: "Marco Palla", category: "War & Crime", price: 22, description: "A historical account of Mussolini.", image: "Mussolini1.jpg" },
    { title: "World War I", author: "john adrian", category: "War & Crime", price: 19, description: "The history of the First World War.", image: "Ww1_.jpg" },
    { title: "World War II", author: "Charles Nilsen", category: "War & Crime", price: 25, description: "The events of the Second World War.", image: "Ww21.jpg" },
    { title: "Pablo Escobar", author: "Roberto Escobar", category: "War & Crime", price: 17, description: "A historical account of Pablo Escobar.", image: "Pablo1.jpg" },
    { title: "Hitler", author: "Adolf Hitler", category: "War & Crime", price: 23, description: "A historical study of Hitler.", image: "Hitler2.jpg" },

    { title: "Rome", author: "Kendric Owens", category: "Worldwide Tourism", price: 20, description: "Discover the history and beauty of Rome.", image: "Rome2.jpg" },
    { title: "Andalucia", author: "Sergio Ramos", category: "Worldwide Tourism", price: 18, description: "Explore the beautiful region of Andalucia.", image: "Andalucia2.jpg" },
    { title: "Grenada", author: "Susan S. Arnold", category: "Worldwide Tourism", price: 16, description: "Discover Grenada and its attractions.", image: "Grenada1.jpg" },
    { title: "Rome Travel Guide", author: "Nash K. Addae", category: "Worldwide Tourism", price: 21, description: "A travel guide to Rome.", image: "Rome1.jpg" },
    { title: "Madrid", author: "Antoine Griezmann", category: "Worldwide Tourism", price: 19, description: "Explore Madrid and its landmarks.", image: "Madrid1.jpg" }
];

function showBookDetails(index) {

    const book = books[index];

    if (!book) return;

    document.getElementById("bookImage").src = book.image;
    document.getElementById("bookTitle").textContent = book.title;
    document.getElementById("bookAuthor").textContent = "Author: " + book.author;
    document.getElementById("bookCategory").textContent = "Category: " + book.category;
    document.getElementById("bookPrice").textContent = "Price: $" + book.price;
    document.getElementById("bookDescription").textContent = book.description;

    document.getElementById("bookModal").style.display = "flex";
}

function closeModal() {
    document.getElementById("bookModal").style.display = "none";
}
