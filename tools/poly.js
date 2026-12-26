(function(){var T=[Int8Array,Uint8Array,Int16Array,Uint16Array,Int32Array,Uint32Array,Float32Array,Float64Array];for(var i=0;i<T.length;i++){var P=T[i].prototype;if(!P.fill)Object.defineProperty(P,'fill',{value:function(v,a,b){a=a||0;b=b===undefined?this.length:b;for(var k=a;k<b;k++)this[k]=v;return this},writable:true,configurable:true});}
if(!Object.entries)Object.entries=function(o){return Object.keys(o).map(function(k){return[k,o[k]]})};if(!Object.values)Object.values=function(o){return Object.keys(o).map(function(k){return o[k]})};
if(!Object.fromEntries)Object.fromEntries=function(e){var o={};Array.from(e).forEach(function(p){o[p[0]]=p[1]});return o};
if(!Array.prototype.flatMap)Object.defineProperty(Array.prototype,'flatMap',{value:function(f,t){var o=[];for(var i=0;i<this.length;i++){var r=f.call(t,this[i],i,this);if(Array.isArray(r))for(var j=0;j<r.length;j++)o.push(r[j]);else o.push(r)}return o},writable:true,configurable:true});
if(!Array.prototype.flat)Object.defineProperty(Array.prototype,'flat',{value:function(){return this.flatMap(function(x){return x})},writable:true,configurable:true});
if(!Array.prototype.at)Object.defineProperty(Array.prototype,'at',{value:function(n){return this[n<0?this.length+n:n]},writable:true,configurable:true});
})();
