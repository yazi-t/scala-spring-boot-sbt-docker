<!DOCTYPE html>
<html lang="en">
<head>
    <script type="text/javascript"
            src="${request.contextPath}/webjars/bootstrap/5.3.3/js/bootstrap.bundle.min.js"></script>
    <link href="${request.contextPath}/webjars/bootstrap/5.3.3/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${request.contextPath}/webjars/bootstrap-icons/1.11.3/font/bootstrap-icons.css">
    <title>Create article</title>
</head>

<body>
<div class="container-fluid">
    <h1>Create article</h1>

    <form action="/article/save" method="post">

        <div class="form-group p-3">
            <label for="in-title">Title</label>
            <input type="text" id="in-title" class="form-control" name="title"/>
        </div>

        <div class="form-group">
            <label for="txt-content">Content</label>
            <textarea class="form-control" id="txt-content" rows="8" placeholder="Type your article here."
                      name="content"></textarea>
        </div>

        <div class="p-3">
            <input type="submit" class="btn btn-outline-dark" value="Save"/>
        </div>

    </form>
</div>

</body>

</html>